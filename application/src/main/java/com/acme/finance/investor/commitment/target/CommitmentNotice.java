package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;

/** A commitment notice as the commitment team keeps it. */
public final class CommitmentNotice {
    private final String code;
    private final String label;
    private final double minimum;
    private int durationMinutes;
    private final int valueDate;
    private final String counterparty;
    private final String category;
    private final String segment;
    private CommitmentNoticeStatus status;

    public CommitmentNotice(
            String code,
            String label,
            double minimum,
            int durationMinutes,
            int valueDate,
            String counterparty,
            String category,
            String segment,
            CommitmentNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.durationMinutes = durationMinutes;
        this.valueDate = valueDate;
        this.counterparty = counterparty;
        this.category = category;
        this.segment = segment;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCategory() {
        return category;
    }

    public String getSegment() {
        return segment;
    }

    public CommitmentNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CommitmentNoticeStatus.REJECTED;
            }
            case REJECTED -> {
                return next == CommitmentNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CommitmentNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round(minimum * (double) durationMinutes * 100.0) / 100.0;
    }

    public CommitmentNotice copy() {
        return new CommitmentNotice(
                code,
                label,
                minimum,
                durationMinutes,
                valueDate,
                counterparty,
                category,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
