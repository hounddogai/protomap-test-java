package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;

/** One statutory return assignment, with what the planners need to act on it. */
public final class StatutoryReturnAssignment {
    private final String code;
    private final String title;
    private String externalRef;
    private final boolean visible;
    private final String name;
    private final double margin;
    private int updatedAt;
    private StatutoryReturnAssignmentStatus status;

    public StatutoryReturnAssignment(
            String code,
            String title,
            String externalRef,
            boolean visible,
            String name,
            double margin,
            int updatedAt,
            StatutoryReturnAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.visible = visible;
        this.name = name;
        this.margin = margin;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public StatutoryReturnAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnAssignmentStatus status) {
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

    public boolean canMoveTo(StatutoryReturnAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((margin - (double) updatedAt) * 100.0) / 100.0;
    }

    public StatutoryReturnAssignment copy() {
        return new StatutoryReturnAssignment(code, title, externalRef, visible, name, margin, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
