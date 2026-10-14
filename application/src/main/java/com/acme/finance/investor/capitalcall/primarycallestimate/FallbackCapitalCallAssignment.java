package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.text.Text;

/** A fallback capital call assignment. Its code is unique within a tenant. */
public final class FallbackCapitalCallAssignment {
    private final String code;
    private String title;
    private int endsAt;
    private final int windowDays;
    private double floorValue;
    private int quantity;
    private final int sequence;
    private FallbackCapitalCallAssignmentStatus status;

    public FallbackCapitalCallAssignment(
            String code,
            String title,
            int endsAt,
            int windowDays,
            double floorValue,
            int quantity,
            int sequence,
            FallbackCapitalCallAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.windowDays = windowDays;
        this.floorValue = floorValue;
        this.quantity = quantity;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getSequence() {
        return sequence;
    }

    public FallbackCapitalCallAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCapitalCallAssignmentStatus status) {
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

    public boolean canMoveTo(FallbackCapitalCallAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FallbackCapitalCallAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback capital call assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fallback capital call assignment", code);
    }

    public double netExposure() {
        return Math.round(((double) endsAt + (double) windowDays) * 100.0) / 100.0;
    }

    public FallbackCapitalCallAssignment copy() {
        return new FallbackCapitalCallAssignment(
                code,
                title,
                endsAt,
                windowDays,
                floorValue,
                quantity,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
