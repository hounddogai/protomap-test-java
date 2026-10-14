package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a variance policy and its current status. */
public final class VariancePolicy {
    private final String code;
    private final String label;
    private final String phone;
    private final int batchSize;
    private final double amount;
    private final double ratio;
    private final String costCenter;
    private final String timezone;
    private final String segment;
    private VariancePolicyStatus status;

    public VariancePolicy(
            String code,
            String label,
            String phone,
            int batchSize,
            double amount,
            double ratio,
            String costCenter,
            String timezone,
            String segment,
            VariancePolicyStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.batchSize = batchSize;
        this.amount = amount;
        this.ratio = ratio;
        this.costCenter = costCenter;
        this.timezone = timezone;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getSegment() {
        return segment;
    }

    public VariancePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(VariancePolicyStatus status) {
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

    public boolean canMoveTo(VariancePolicyStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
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
                return next == VariancePolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VariancePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round(amount * (double) batchSize * 100.0) / 100.0;
    }

    public VariancePolicy copy() {
        return new VariancePolicy(code, label, phone, batchSize, amount, ratio, costCenter, timezone, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
