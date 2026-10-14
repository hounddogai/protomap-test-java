package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tax return reservation, with what the planners need to act on it. */
public final class TaxReturnReservation {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private int createdAt;
    private final double ceiling;
    private final Map<String, String> attributes;
    private final double amount;
    private final double exposure;
    private final boolean approved;
    private TaxReturnReservationStatus status;

    public TaxReturnReservation(
            String code,
            String name,
            int durationMinutes,
            int createdAt,
            double ceiling,
            Map<String, String> attributes,
            double amount,
            double exposure,
            boolean approved,
            TaxReturnReservationStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.attributes = attributes;
        this.amount = amount;
        this.exposure = exposure;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isApproved() {
        return approved;
    }

    public TaxReturnReservationStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnReservationStatus next) {
        switch (status) {
            case NEW -> {
                return next == TaxReturnReservationStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TaxReturnReservationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedTotal() {
        return Math.round(((double) durationMinutes - (double) createdAt) * 100.0) / 100.0;
    }

    public TaxReturnReservation copy() {
        return new TaxReturnReservation(
                code,
                name,
                durationMinutes,
                createdAt,
                ceiling,
                attributes,
                amount,
                exposure,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
