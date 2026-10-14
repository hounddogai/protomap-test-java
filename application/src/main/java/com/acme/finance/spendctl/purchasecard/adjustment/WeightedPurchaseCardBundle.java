package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;

/** One weighted purchase card bundle, with what the planners need to act on it. */
public final class WeightedPurchaseCardBundle {
    private final String code;
    private final String label;
    private final double minimum;
    private final double margin;
    private final double rate;
    private final String costCenter;
    private final boolean approved;
    private final int limit;
    private final String glAccount;
    private final double ratio;
    private WeightedPurchaseCardBundleStatus status;

    public WeightedPurchaseCardBundle(
            String code,
            String label,
            double minimum,
            double margin,
            double rate,
            String costCenter,
            boolean approved,
            int limit,
            String glAccount,
            double ratio,
            WeightedPurchaseCardBundleStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.margin = margin;
        this.rate = rate;
        this.costCenter = costCenter;
        this.approved = approved;
        this.limit = limit;
        this.glAccount = glAccount;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public double getRate() {
        return rate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getRatio() {
        return ratio;
    }

    public WeightedPurchaseCardBundleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPurchaseCardBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedPurchaseCardBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPurchaseCardBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted purchase card bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedVolume() {
        return Math.round((margin - (double) limit) * 100.0) / 100.0;
    }

    public WeightedPurchaseCardBundle copy() {
        return new WeightedPurchaseCardBundle(
                code,
                label,
                minimum,
                margin,
                rate,
                costCenter,
                approved,
                limit,
                glAccount,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
