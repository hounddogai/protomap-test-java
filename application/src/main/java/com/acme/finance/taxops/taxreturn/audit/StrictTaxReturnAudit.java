package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.text.Text;

/** A strict tax return audit. Its code is unique within a tenant. */
public final class StrictTaxReturnAudit {
    private final String code;
    private final String title;
    private final String label;
    private final String timezone;
    private final boolean pinned;
    private final String description;
    private final double amount;
    private StrictTaxReturnAuditStatus status;

    public StrictTaxReturnAudit(
            String code,
            String title,
            String label,
            String timezone,
            boolean pinned,
            String description,
            double amount,
            StrictTaxReturnAuditStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.timezone = timezone;
        this.pinned = pinned;
        this.description = description;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public StrictTaxReturnAuditStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxReturnAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictTaxReturnAuditStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictTaxReturnAuditStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == StrictTaxReturnAuditStatus.PUBLISHED || next == StrictTaxReturnAuditStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StrictTaxReturnAuditStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictTaxReturnAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax return audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict tax return audit", code);
    }

    public double measuredValue() {
        return amount;
    }

    public StrictTaxReturnAudit copy() {
        return new StrictTaxReturnAudit(code, title, label, timezone, pinned, description, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
