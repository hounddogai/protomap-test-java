package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One fund budget, with what the planners need to act on it. */
public final class FundBudget {
    private String code;
    private String label;
    private final double discount;
    private double exposure;
    private final Map<String, String> attributes;
    private String country;
    private final double minimum;
    private final int valueDate;
    private final String counterparty;
    private final String contactEmail;
    private final int quantity;
    private FundBudgetStatus status;

    public FundBudget(
            String code,
            String label,
            double discount,
            double exposure,
            Map<String, String> attributes,
            String country,
            double minimum,
            int valueDate,
            String counterparty,
            String contactEmail,
            int quantity,
            FundBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.exposure = exposure;
        this.attributes = attributes;
        this.country = country;
        this.minimum = minimum;
        this.valueDate = valueDate;
        this.counterparty = counterparty;
        this.contactEmail = contactEmail;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getDiscount() {
        return discount;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getQuantity() {
        return quantity;
    }

    public FundBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FundBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FundBudgetStatus.RESOLVED || next == FundBudgetStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FundBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FundBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fund budget", code);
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

    public double adjustedTotal() {
        return Math.round((discount + (double) valueDate) * 100.0) / 100.0;
    }

    public FundBudget copy() {
        return new FundBudget(
                code,
                label,
                discount,
                exposure,
                attributes,
                country,
                minimum,
                valueDate,
                counterparty,
                contactEmail,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
