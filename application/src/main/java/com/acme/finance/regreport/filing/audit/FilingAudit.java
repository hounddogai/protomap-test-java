package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.text.Text;

/** A filing audit as the filing team keeps it. */
public final class FilingAudit {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private String notes;
    private final int durationMinutes;
    private final String costCenter;
    private FilingAuditStatus status;

    public FilingAudit(
            String code,
            String name,
            String fiscalPeriod,
            String notes,
            int durationMinutes,
            String costCenter,
            FilingAuditStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.notes = notes;
        this.durationMinutes = durationMinutes;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public FilingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAuditStatus status) {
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

    public boolean canMoveTo(FilingAuditStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FilingAuditStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == FilingAuditStatus.REOPENED || next == FilingAuditStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public FilingAudit copy() {
        return new FilingAudit(code, name, fiscalPeriod, notes, durationMinutes, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
