package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;

/** The record of a journal template and its current status. */
public final class JournalTemplate {
    private String code;
    private String name;
    private final double taxRate;
    private double approvalLimit;
    private final int batchSize;
    private double fxRate;
    private final int limit;
    private int version;
    private final int graceDays;
    private final double ceiling;
    private JournalTemplateStatus status;

    public JournalTemplate(
            String code,
            String name,
            double taxRate,
            double approvalLimit,
            int batchSize,
            double fxRate,
            int limit,
            int version,
            int graceDays,
            double ceiling,
            JournalTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.approvalLimit = approvalLimit;
        this.batchSize = batchSize;
        this.fxRate = fxRate;
        this.limit = limit;
        this.version = version;
        this.graceDays = graceDays;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getLimit() {
        return limit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public JournalTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(JournalTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == JournalTemplateStatus.ACTIVE;
            }
            case PENDING -> {
                return next == JournalTemplateStatus.ACTIVE || next == JournalTemplateStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) version + (double) batchSize) * 100.0) / 100.0;
    }

    public JournalTemplate copy() {
        return new JournalTemplate(
                code,
                name,
                taxRate,
                approvalLimit,
                batchSize,
                fxRate,
                limit,
                version,
                graceDays,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
