package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.text.Text;

/** A strict plan version reservation as the plan version team keeps it. */
public final class StrictPlanVersionReservation {
    private String code;
    private String title;
    private int revision;
    private int version;
    private final String notes;
    private StrictPlanVersionReservationStatus status;

    public StrictPlanVersionReservation(
            String code,
            String title,
            int revision,
            int version,
            String notes,
            StrictPlanVersionReservationStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.version = version;
        this.notes = notes;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getNotes() {
        return notes;
    }

    public StrictPlanVersionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPlanVersionReservationStatus status) {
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

    public boolean canMoveTo(StrictPlanVersionReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StrictPlanVersionReservationStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(StrictPlanVersionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict plan version reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "strict plan version reservation", code);
    }

    public double netTotal() {
        return Math.round(((double) revision - (double) version) * 100.0) / 100.0;
    }

    public StrictPlanVersionReservation copy() {
        return new StrictPlanVersionReservation(code, title, revision, version, notes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
