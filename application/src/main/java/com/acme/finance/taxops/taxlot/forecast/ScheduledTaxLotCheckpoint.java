package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;

/** A scheduled tax lot checkpoint. Its code is unique within a tenant. */
public final class ScheduledTaxLotCheckpoint {
    private String code;
    private final String title;
    private final boolean pinned;
    private final boolean archived;
    private String externalRef;
    private int durationMinutes;
    private final String contactEmail;
    private ScheduledTaxLotCheckpointStatus status;

    public ScheduledTaxLotCheckpoint(
            String code,
            String title,
            boolean pinned,
            boolean archived,
            String externalRef,
            int durationMinutes,
            String contactEmail,
            ScheduledTaxLotCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.archived = archived;
        this.externalRef = externalRef;
        this.durationMinutes = durationMinutes;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ScheduledTaxLotCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxLotCheckpointStatus status) {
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

    public boolean canMoveTo(ScheduledTaxLotCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledTaxLotCheckpointStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ScheduledTaxLotCheckpointStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledTaxLotCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax lot checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled tax lot checkpoint", code);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public ScheduledTaxLotCheckpoint copy() {
        return new ScheduledTaxLotCheckpoint(
                code,
                title,
                pinned,
                archived,
                externalRef,
                durationMinutes,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
