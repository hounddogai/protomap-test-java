package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.text.Text;

/** The record of a deferral summary and its current status. */
public final class DeferralSummary {
    private String code;
    private String label;
    private final int durationMinutes;
    private final double fxRate;
    private final int priority;
    private String checksum;
    private final boolean pinned;
    private final double score;
    private String ledgerCode;
    private DeferralSummaryStatus status;

    public DeferralSummary(
            String code,
            String label,
            int durationMinutes,
            double fxRate,
            int priority,
            String checksum,
            boolean pinned,
            double score,
            String ledgerCode,
            DeferralSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.fxRate = fxRate;
        this.priority = priority;
        this.checksum = checksum;
        this.pinned = pinned;
        this.score = score;
        this.ledgerCode = ledgerCode;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getScore() {
        return score;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public DeferralSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DeferralSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) durationMinutes - score) * 100.0) / 100.0;
    }

    public DeferralSummary copy() {
        return new DeferralSummary(
                code,
                label,
                durationMinutes,
                fxRate,
                priority,
                checksum,
                pinned,
                score,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
