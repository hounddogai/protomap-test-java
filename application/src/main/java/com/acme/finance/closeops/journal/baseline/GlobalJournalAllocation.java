package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;

/** A global journal allocation. Its code is unique within a tenant. */
public final class GlobalJournalAllocation {
    private final String code;
    private final String title;
    private int revision;
    private final double interestRate;
    private final int attempts;
    private final String entityCode;
    private final int tenorDays;
    private final String costCenter;
    private final String fiscalPeriod;
    private final String locale;
    private GlobalJournalAllocationStatus status;

    public GlobalJournalAllocation(
            String code,
            String title,
            int revision,
            double interestRate,
            int attempts,
            String entityCode,
            int tenorDays,
            String costCenter,
            String fiscalPeriod,
            String locale,
            GlobalJournalAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.entityCode = entityCode;
        this.tenorDays = tenorDays;
        this.costCenter = costCenter;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLocale() {
        return locale;
    }

    public GlobalJournalAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalJournalAllocationStatus status) {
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

    public boolean canMoveTo(GlobalJournalAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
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
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(GlobalJournalAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global journal allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) tenorDays + (double) revision) * 100.0) / 100.0;
    }

    public GlobalJournalAllocation copy() {
        return new GlobalJournalAllocation(
                code,
                title,
                revision,
                interestRate,
                attempts,
                entityCode,
                tenorDays,
                costCenter,
                fiscalPeriod,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
