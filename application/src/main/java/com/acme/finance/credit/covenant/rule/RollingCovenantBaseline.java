package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;

/** A rolling covenant baseline as the covenant team keeps it. */
public final class RollingCovenantBaseline {
    private String code;
    private String title;
    private int endsAt;
    private final boolean visible;
    private String notes;
    private RollingCovenantBaselineStatus status;

    public RollingCovenantBaseline(
            String code,
            String title,
            int endsAt,
            boolean visible,
            String notes,
            RollingCovenantBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.visible = visible;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public RollingCovenantBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCovenantBaselineStatus status) {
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

    public boolean canMoveTo(RollingCovenantBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingCovenantBaselineStatus.PUBLISHED || next == RollingCovenantBaselineStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RollingCovenantBaselineStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RollingCovenantBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingCovenantBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling covenant baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public RollingCovenantBaseline copy() {
        return new RollingCovenantBaseline(code, title, endsAt, visible, notes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
