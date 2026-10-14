package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;

/** A statutory return request as the statutory return team keeps it. */
public final class StatutoryReturnRequest {
    private String code;
    private final String label;
    private final int sequence;
    private int windowDays;
    private final int capacity;
    private final double principal;
    private StatutoryReturnRequestStatus status;

    public StatutoryReturnRequest(
            String code,
            String label,
            int sequence,
            int windowDays,
            int capacity,
            double principal,
            StatutoryReturnRequestStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.windowDays = windowDays;
        this.capacity = capacity;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrincipal() {
        return principal;
    }

    public StatutoryReturnRequestStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StatutoryReturnRequestStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == StatutoryReturnRequestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "statutory return request", code);
    }

    public double weightedLoad() {
        return Math.round((double) capacity * (double) windowDays * 100.0) / 100.0;
    }

    public StatutoryReturnRequest copy() {
        return new StatutoryReturnRequest(code, label, sequence, windowDays, capacity, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
