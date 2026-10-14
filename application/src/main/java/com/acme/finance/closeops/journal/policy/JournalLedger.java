package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;

/** The record of a journal ledger and its current status. */
public final class JournalLedger {
    private final String code;
    private String label;
    private final int tenorDays;
    private final double rate;
    private String entityCode;
    private String region;
    private final int limit;
    private final double threshold;
    private final double approvalLimit;
    private final int windowDays;
    private final double principal;
    private JournalLedgerStatus status;

    public JournalLedger(
            String code,
            String label,
            int tenorDays,
            double rate,
            String entityCode,
            String region,
            int limit,
            double threshold,
            double approvalLimit,
            int windowDays,
            double principal,
            JournalLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.rate = rate;
        this.entityCode = entityCode;
        this.region = region;
        this.limit = limit;
        this.threshold = threshold;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.principal = principal;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public double getRate() {
        return rate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getLimit() {
        return limit;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public JournalLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(JournalLedgerStatus status) {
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

    public boolean canMoveTo(JournalLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == JournalLedgerStatus.READY || next == JournalLedgerStatus.STOPPED;
            }
            case WARMING -> {
                return next == JournalLedgerStatus.DRAINING || next == JournalLedgerStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == JournalLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(JournalLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) windowDays - approvalLimit) * 100.0) / 100.0;
    }

    public JournalLedger copy() {
        return new JournalLedger(
                code,
                label,
                tenorDays,
                rate,
                entityCode,
                region,
                limit,
                threshold,
                approvalLimit,
                windowDays,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
