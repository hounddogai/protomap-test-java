package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A amortization estimate. Its code is unique within a tenant. */
public final class AmortizationEstimate {
    private final String code;
    private String label;
    private int sequence;
    private final String country;
    private double minimum;
    private final double approvalLimit;
    private double amount;
    private final Map<String, String> attributes;
    private final double ceiling;
    private final double cost;
    private AmortizationEstimateStatus status;

    public AmortizationEstimate(
            String code,
            String label,
            int sequence,
            String country,
            double minimum,
            double approvalLimit,
            double amount,
            Map<String, String> attributes,
            double ceiling,
            double cost,
            AmortizationEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.country = country;
        this.minimum = minimum;
        this.approvalLimit = approvalLimit;
        this.amount = amount;
        this.attributes = attributes;
        this.ceiling = ceiling;
        this.cost = cost;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getCountry() {
        return country;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getCost() {
        return cost;
    }

    public AmortizationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AmortizationEstimateStatus.GRANTED;
            }
            case GRANTED -> {
                return next == AmortizationEstimateStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AmortizationEstimateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double effectiveExposure() {
        return Math.round((amount + approvalLimit) * 100.0) / 100.0;
    }

    public AmortizationEstimate copy() {
        return new AmortizationEstimate(
                code,
                label,
                sequence,
                country,
                minimum,
                approvalLimit,
                amount,
                attributes,
                ceiling,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
