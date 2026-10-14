package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.text.Text;

/** The record of a default billing snapshot and its current status. */
public final class DefaultBillingSnapshot {
    private String code;
    private String name;
    private int endsAt;
    private final double rate;
    private String title;
    private String notes;
    private DefaultBillingSnapshotStatus status;

    public DefaultBillingSnapshot(
            String code,
            String name,
            int endsAt,
            double rate,
            String title,
            String notes,
            DefaultBillingSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.rate = rate;
        this.title = title;
        this.notes = notes;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRate() {
        return rate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public DefaultBillingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultBillingSnapshotStatus status) {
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

    public boolean canMoveTo(DefaultBillingSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == DefaultBillingSnapshotStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == DefaultBillingSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultBillingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default billing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) endsAt - rate) * 100.0) / 100.0;
    }

    public DefaultBillingSnapshot copy() {
        return new DefaultBillingSnapshot(code, name, endsAt, rate, title, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
