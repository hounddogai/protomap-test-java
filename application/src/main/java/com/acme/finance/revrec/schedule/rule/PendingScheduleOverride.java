package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;

/** A pending schedule override. Its code is unique within a tenant. */
public final class PendingScheduleOverride {
    private final String code;
    private final String label;
    private final String source;
    private final String invoiceRef;
    private int version;
    private final int revision;
    private final String timezone;
    private int updatedAt;
    private final String glAccount;
    private PendingScheduleOverrideStatus status;

    public PendingScheduleOverride(
            String code,
            String label,
            String source,
            String invoiceRef,
            int version,
            int revision,
            String timezone,
            int updatedAt,
            String glAccount,
            PendingScheduleOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.invoiceRef = invoiceRef;
        this.version = version;
        this.revision = revision;
        this.timezone = timezone;
        this.updatedAt = updatedAt;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getRevision() {
        return revision;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PendingScheduleOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingScheduleOverrideStatus status) {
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

    public boolean canMoveTo(PendingScheduleOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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

    public void moveTo(PendingScheduleOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending schedule override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending schedule override", code);
    }

    public double effectiveTotal() {
        return Math.round((double) version * (double) revision * 100.0) / 100.0;
    }

    public PendingScheduleOverride copy() {
        return new PendingScheduleOverride(
                code,
                label,
                source,
                invoiceRef,
                version,
                revision,
                timezone,
                updatedAt,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
