package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;

/** One legacy bank statement policy, with what the planners need to act on it. */
public final class LegacyBankStatementPolicy {
    private final String code;
    private String label;
    private String segment;
    private final double maximum;
    private final String costCenter;
    private double weight;
    private final String summary;
    private int batchSize;
    private int durationMinutes;
    private LegacyBankStatementPolicyStatus status;

    public LegacyBankStatementPolicy(
            String code,
            String label,
            String segment,
            double maximum,
            String costCenter,
            double weight,
            String summary,
            int batchSize,
            int durationMinutes,
            LegacyBankStatementPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.maximum = maximum;
        this.costCenter = costCenter;
        this.weight = weight;
        this.summary = summary;
        this.batchSize = batchSize;
        this.durationMinutes = durationMinutes;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getSummary() {
        return summary;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public LegacyBankStatementPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyBankStatementPolicyStatus status) {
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

    public boolean canMoveTo(LegacyBankStatementPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyBankStatementPolicyStatus.REVOKED || next == LegacyBankStatementPolicyStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LegacyBankStatementPolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyBankStatementPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy bank statement policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveExposure() {
        return Math.round((maximum - (double) batchSize) * 100.0) / 100.0;
    }

    public LegacyBankStatementPolicy copy() {
        return new LegacyBankStatementPolicy(
                code,
                label,
                segment,
                maximum,
                costCenter,
                weight,
                summary,
                batchSize,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
