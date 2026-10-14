package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One allocation estimate, with what the planners need to act on it. */
public final class AllocationEstimate {
    private String code;
    private String name;
    private final int bookingDate;
    private final List<String> tags;
    private final String counterparty;
    private String country;
    private double fxRate;
    private int expiresAt;
    private final int durationMinutes;
    private final double taxRate;
    private AllocationEstimateStatus status;

    public AllocationEstimate(
            String code,
            String name,
            int bookingDate,
            List<String> tags,
            String counterparty,
            String country,
            double fxRate,
            int expiresAt,
            int durationMinutes,
            double taxRate,
            AllocationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.tags = tags;
        this.counterparty = counterparty;
        this.country = country;
        this.fxRate = fxRate;
        this.expiresAt = expiresAt;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public AllocationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationEstimateStatus status) {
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

    public boolean canMoveTo(AllocationEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AllocationEstimateStatus.REVOKED;
            }
            case REVOKED -> {
                return next == AllocationEstimateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round(((double) bookingDate + fxRate) * 100.0) / 100.0;
    }

    public AllocationEstimate copy() {
        return new AllocationEstimate(
                code,
                name,
                bookingDate,
                tags,
                counterparty,
                country,
                fxRate,
                expiresAt,
                durationMinutes,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
