package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.text.Text;

/** One allocation exception, with what the planners need to act on it. */
public final class AllocationException {
    private final String code;
    private String name;
    private int startsAt;
    private final boolean archived;
    private int tenorDays;
    private final String contactEmail;
    private final int attempts;
    private final double budget;
    private final int expiresAt;
    private AllocationExceptionStatus status;

    public AllocationException(
            String code,
            String name,
            int startsAt,
            boolean archived,
            int tenorDays,
            String contactEmail,
            int attempts,
            double budget,
            int expiresAt,
            AllocationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.archived = archived;
        this.tenorDays = tenorDays;
        this.contactEmail = contactEmail;
        this.attempts = attempts;
        this.budget = budget;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getBudget() {
        return budget;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public AllocationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationExceptionStatus status) {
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

    public boolean canMoveTo(AllocationExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationExceptionStatus.IN_REVIEW || next == AllocationExceptionStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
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

    public void moveTo(AllocationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "allocation exception", code);
    }

    public double effectiveTotal() {
        return Math.round((budget + (double) attempts) * 100.0) / 100.0;
    }

    public AllocationException copy() {
        return new AllocationException(
                code,
                name,
                startsAt,
                archived,
                tenorDays,
                contactEmail,
                attempts,
                budget,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
