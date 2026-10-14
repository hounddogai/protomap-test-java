package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;
import java.util.Optional;

/** Keeps amortization templates by code. */
public interface AmortizationTemplateStore {
    Optional<AmortizationTemplate> find(String code);

    void save(AmortizationTemplate item);

    boolean remove(String code);

    List<AmortizationTemplate> list();
}
