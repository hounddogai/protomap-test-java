package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.text.Text;

/** One contract segment, with what the planners need to act on it. */
public final class ContractSegment {
    private final String code;
    private String label;
    private final double score;
    private final int durationMinutes;
    private int tenorDays;
    private int valueDate;
    private int createdAt;
    private final int limit;
    private ContractSegmentStatus status;

    public ContractSegment(
            String code,
            String label,
            double score,
            int durationMinutes,
            int tenorDays,
            int valueDate,
            int createdAt,
            int limit,
            ContractSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.durationMinutes = durationMinutes;
        this.tenorDays = tenorDays;
        this.valueDate = valueDate;
        this.createdAt = createdAt;
        this.limit = limit;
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

    public double getScore() {
        return score;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getLimit() {
        return limit;
    }

    public ContractSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ContractSegmentStatus status) {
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

    public boolean canMoveTo(ContractSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ContractSegmentStatus.REVOKED || next == ContractSegmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ContractSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ContractSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "contract segment", code);
    }

    public double projectedLoad() {
        return Math.round(((double) limit + (double) tenorDays) * 100.0) / 100.0;
    }

    public ContractSegment copy() {
        return new ContractSegment(code, label, score, durationMinutes, tenorDays, valueDate, createdAt, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
