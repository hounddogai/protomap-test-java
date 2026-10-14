package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;

/** A renewal reservation. Its code is unique within a tenant. */
public final class RenewalReservation {
    private final String code;
    private final String name;
    private final int limit;
    private final boolean visible;
    private int revision;
    private final double weight;
    private final String glAccount;
    private final String locale;
    private int expiresAt;
    private RenewalReservationStatus status;

    public RenewalReservation(
            String code,
            String name,
            int limit,
            boolean visible,
            int revision,
            double weight,
            String glAccount,
            String locale,
            int expiresAt,
            RenewalReservationStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.visible = visible;
        this.revision = revision;
        this.weight = weight;
        this.glAccount = glAccount;
        this.locale = locale;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getWeight() {
        return weight;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLocale() {
        return locale;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public RenewalReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalReservationStatus status) {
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

    public boolean canMoveTo(RenewalReservationStatus next) {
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
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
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

    public void moveTo(RenewalReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "renewal reservation", code);
    }

    public double projectedTotal() {
        return Math.round(((double) revision + weight) * 100.0) / 100.0;
    }

    public RenewalReservation copy() {
        return new RenewalReservation(
                code,
                name,
                limit,
                visible,
                revision,
                weight,
                glAccount,
                locale,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
