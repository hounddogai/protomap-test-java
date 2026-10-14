package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.text.Text;

/** A bank statement reservation. Its code is unique within a tenant. */
public final class BankStatementReservation {
    private String code;
    private final String title;
    private int createdAt;
    private final String country;
    private final String locale;
    private final String category;
    private final double threshold;
    private final int attempts;
    private final boolean active;
    private final double maximum;
    private final boolean pinned;
    private BankStatementReservationStatus status;

    public BankStatementReservation(
            String code,
            String title,
            int createdAt,
            String country,
            String locale,
            String category,
            double threshold,
            int attempts,
            boolean active,
            double maximum,
            boolean pinned,
            BankStatementReservationStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.country = country;
        this.locale = locale;
        this.category = category;
        this.threshold = threshold;
        this.attempts = attempts;
        this.active = active;
        this.maximum = maximum;
        this.pinned = pinned;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCountry() {
        return country;
    }

    public String getLocale() {
        return locale;
    }

    public String getCategory() {
        return category;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isActive() {
        return active;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public BankStatementReservationStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementReservationStatus status) {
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

    public boolean canMoveTo(BankStatementReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BankStatementReservationStatus.CLOSED;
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

    public void moveTo(BankStatementReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveLoad() {
        return Math.round(threshold * (double) createdAt * 100.0) / 100.0;
    }

    public BankStatementReservation copy() {
        return new BankStatementReservation(
                code,
                title,
                createdAt,
                country,
                locale,
                category,
                threshold,
                attempts,
                active,
                maximum,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
