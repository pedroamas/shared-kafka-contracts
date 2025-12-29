package org.example.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.common.Recipe;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudBodegaDTO {
    private Long idPlato;
    private Recipe recipe;
}
