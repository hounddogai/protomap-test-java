package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;

/** A weighted tax return forecast as the tax return team keeps it. */
public final class WeightedTaxReturnForecast {
    private String code;
    private String label;
    private double weight;
    private double taxRate;
    private final String segment;
    private final double interestRate;
    private String reviewer;
    private final boolean approved;
    private WeightedTaxReturnForecastStatus status;

    public WeightedTaxReturnForecast(
            String code,
            String label,
            double weight,
            double taxRate,
            String segment,
            double interestRate,
            String reviewer,
            boolean approved,
            WeightedTaxReturnForecastStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.taxRate = taxRate;
        this.segment = segment;
        this.interestRate = interestRate;
        this.reviewer = reviewer;
        this.approved = approved;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public boolean isApproved() {
        return approved;
    }

    public WeightedTaxReturnForecastStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedTaxReturnForecastStatus status) {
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

    public boolean canMoveTo(WeightedTaxReturnForecastStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WeightedTaxReturnForecastStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedTaxReturnForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted tax return forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted tax return forecast", code);
    }

    public double effectiveLoad() {
        return Math.round((interestRate + weight) * 100.0) / 100.0;
    }

    public WeightedTaxReturnForecast copy() {
        return new WeightedTaxReturnForecast(
                code,
                label,
                weight,
                taxRate,
                segment,
                interestRate,
                reviewer,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
