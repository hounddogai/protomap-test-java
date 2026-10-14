package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.text.Text;

/** A regional policy breach quota as the policy breach team keeps it. */
public final class RegionalPolicyBreachQuota {
    private String code;
    private final String title;
    private String category;
    private String name;
    private final String label;
    private final String fiscalPeriod;
    private double maximum;
    private RegionalPolicyBreachQuotaStatus status;

    public RegionalPolicyBreachQuota(
            String code,
            String title,
            String category,
            String name,
            String label,
            String fiscalPeriod,
            double maximum,
            RegionalPolicyBreachQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.name = name;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public RegionalPolicyBreachQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPolicyBreachQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalPolicyBreachQuotaStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalPolicyBreachQuotaStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == RegionalPolicyBreachQuotaStatus.PUBLISHED || next == RegionalPolicyBreachQuotaStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RegionalPolicyBreachQuotaStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalPolicyBreachQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional policy breach quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional policy breach quota", code);
    }

    public double measuredValue() {
        return maximum;
    }

    public RegionalPolicyBreachQuota copy() {
        return new RegionalPolicyBreachQuota(code, title, category, name, label, fiscalPeriod, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
