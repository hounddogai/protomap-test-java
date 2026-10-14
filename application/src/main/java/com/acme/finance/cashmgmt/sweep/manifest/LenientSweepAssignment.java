package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.text.Text;

/** A lenient sweep assignment. Its code is unique within a tenant. */
public final class LenientSweepAssignment {
    private String code;
    private String title;
    private final int attempts;
    private double margin;
    private final double budget;
    private final double principal;
    private LenientSweepAssignmentStatus status;

    public LenientSweepAssignment(
            String code,
            String title,
            int attempts,
            double margin,
            double budget,
            double principal,
            LenientSweepAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.margin = margin;
        this.budget = budget;
        this.principal = principal;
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

    public int getAttempts() {
        return attempts;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getBudget() {
        return budget;
    }

    public double getPrincipal() {
        return principal;
    }

    public LenientSweepAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientSweepAssignmentStatus status) {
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

    public boolean canMoveTo(LenientSweepAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientSweepAssignmentStatus.GRANTED || next == LenientSweepAssignmentStatus.EXPIRED;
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

    public void moveTo(LenientSweepAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient sweep assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient sweep assignment", code);
    }

    public double effectiveExposure() {
        return Math.round((double) attempts * margin * 100.0) / 100.0;
    }

    public LenientSweepAssignment copy() {
        return new LenientSweepAssignment(code, title, attempts, margin, budget, principal, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
