package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.text.Text;

/** A weighted policy breach mapping as the policy breach team keeps it. */
public final class WeightedPolicyBreachMapping {
    private final String code;
    private final String label;
    private final String description;
    private final double discount;
    private int startsAt;
    private final String summary;
    private final double minimum;
    private final String costCenter;
    private WeightedPolicyBreachMappingStatus status;

    public WeightedPolicyBreachMapping(
            String code,
            String label,
            String description,
            double discount,
            int startsAt,
            String summary,
            double minimum,
            String costCenter,
            WeightedPolicyBreachMappingStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.discount = discount;
        this.startsAt = startsAt;
        this.summary = summary;
        this.minimum = minimum;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public double getDiscount() {
        return discount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSummary() {
        return summary;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public WeightedPolicyBreachMappingStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPolicyBreachMappingStatus status) {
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

    public boolean canMoveTo(WeightedPolicyBreachMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedPolicyBreachMappingStatus.REVOKED || next == WeightedPolicyBreachMappingStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == WeightedPolicyBreachMappingStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPolicyBreachMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted policy breach mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) startsAt * discount * 100.0) / 100.0;
    }

    public WeightedPolicyBreachMapping copy() {
        return new WeightedPolicyBreachMapping(
                code,
                label,
                description,
                discount,
                startsAt,
                summary,
                minimum,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
