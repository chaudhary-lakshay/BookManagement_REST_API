package in.lakshay.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@Entity
@Table(name = "bookRestApi")
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long id;

	@Column
	@NotBlank(message = "Title must not be blank")
	private String title;

	@Column
	@NotBlank(message = "Author must not be blank")
	private String author;

	@Column
	@NotNull(message = "Price must not be null")
	@Positive(message = "Price must be positive")
	private Double price;

}
