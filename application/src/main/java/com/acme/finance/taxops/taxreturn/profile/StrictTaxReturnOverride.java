package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;

/** A strict tax return override. Its code is unique within a tenant. */
public final class StrictTaxReturnOverride {
    private String code;
    private final String label;
    private final String entityCode;
    private final double rate;
    private String category;
    private final String locale;
    private final double taxRate;
    private final double ratio;
    private final String description;
    private final String summary;
    private double budget;
    private StrictTaxReturnOverrideStatus status;

    public StrictTaxReturnOverride(
            String code,
            String label,
            String entityCode,
            double rate,
            String category,
            String locale,
            double taxRate,
            double ratio,
            String description,
            String summary,
            double budget,
            StrictTaxReturnOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.rate = rate;
        this.category = category;
        this.locale = locale;
        this.taxRate = taxRate;
        this.ratio = ratio;
        this.description = description;
        this.summary = summary;
        this.budget = budget;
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

    public String getEntityCode() {
        return entityCode;
    }

    public double getRate() {
        return rate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocale() {
        return locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public String getDescription() {
        return description;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public StrictTaxReturnOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxReturnOverrideStatus status) {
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

    public boolean canMoveTo(StrictTaxReturnOverrideStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == StrictTaxReturnOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictTaxReturnOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax return override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedExposure() {
        return Math.round((rate - budget) * 100.0) / 100.0;
    }

    public StrictTaxReturnOverride copy() {
        return new StrictTaxReturnOverride(
                code,
                label,
                entityCode,
                rate,
                category,
                locale,
                taxRate,
                ratio,
                description,
                summary,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
