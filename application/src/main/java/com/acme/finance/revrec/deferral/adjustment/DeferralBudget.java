package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A deferral budget as the deferral team keeps it. */
public final class DeferralBudget {
    private final String code;
    private final String title;
    private int durationMinutes;
    private final double maximum;
    private int startsAt;
    private final Map<String, String> attributes;
    private final int bookingDate;
    private final double ratio;
    private String unit;
    private final int graceDays;
    private String externalRef;
    private DeferralBudgetStatus status;

    public DeferralBudget(
            String code,
            String title,
            int durationMinutes,
            double maximum,
            int startsAt,
            Map<String, String> attributes,
            int bookingDate,
            double ratio,
            String unit,
            int graceDays,
            String externalRef,
            DeferralBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.attributes = attributes;
        this.bookingDate = bookingDate;
        this.ratio = ratio;
        this.unit = unit;
        this.graceDays = graceDays;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getRatio() {
        return ratio;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public DeferralBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralBudgetStatus status) {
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

    public boolean canMoveTo(DeferralBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DeferralBudgetStatus.APPROVED;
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
                return next == DeferralBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DeferralBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "deferral budget", code);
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

    public double projectedLoad() {
        return Math.round(((double) durationMinutes + (double) startsAt) * 100.0) / 100.0;
    }

    public DeferralBudget copy() {
        return new DeferralBudget(
                code,
                title,
                durationMinutes,
                maximum,
                startsAt,
                attributes,
                bookingDate,
                ratio,
                unit,
                graceDays,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
