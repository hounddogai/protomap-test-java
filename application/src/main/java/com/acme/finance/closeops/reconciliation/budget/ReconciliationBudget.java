package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.text.Text;

/** The record of a reconciliation budget and its current status. */
public final class ReconciliationBudget {
    private String code;
    private String title;
    private int endsAt;
    private final int bookingDate;
    private int revision;
    private final boolean archived;
    private String ownerId;
    private ReconciliationBudgetStatus status;

    public ReconciliationBudget(
            String code,
            String title,
            int endsAt,
            int bookingDate,
            int revision,
            boolean archived,
            String ownerId,
            ReconciliationBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.bookingDate = bookingDate;
        this.revision = revision;
        this.archived = archived;
        this.ownerId = ownerId;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public ReconciliationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationBudgetStatus status) {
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

    public boolean canMoveTo(ReconciliationBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "reconciliation budget", code);
    }

    public double projectedValue() {
        return Math.round(((double) bookingDate + (double) endsAt) * 100.0) / 100.0;
    }

    public ReconciliationBudget copy() {
        return new ReconciliationBudget(code, title, endsAt, bookingDate, revision, archived, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
