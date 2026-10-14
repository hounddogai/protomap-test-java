package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A contract group. Its code is unique within a tenant. */
public final class ContractGroup {
    private final String code;
    private String label;
    private double taxRate;
    private final Map<String, String> attributes;
    private double discount;
    private ContractGroupStatus status;

    public ContractGroup(
            String code,
            String label,
            double taxRate,
            Map<String, String> attributes,
            double discount,
            ContractGroupStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.attributes = attributes;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public ContractGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ContractGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == ContractGroupStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ContractGroupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ContractGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netValue() {
        return Math.round((discount - taxRate) * 100.0) / 100.0;
    }

    public ContractGroup copy() {
        return new ContractGroup(code, label, taxRate, attributes, discount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
