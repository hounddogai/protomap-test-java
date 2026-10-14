package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.text.Text;

/** The record of a rolling headcount plan template and its current status. */
public final class RollingHeadcountPlanTemplate {
    private String code;
    private final String title;
    private int bookingDate;
    private int quantity;
    private int version;
    private final boolean active;
    private final double ceiling;
    private final double threshold;
    private String timezone;
    private final String currency;
    private RollingHeadcountPlanTemplateStatus status;

    public RollingHeadcountPlanTemplate(
            String code,
            String title,
            int bookingDate,
            int quantity,
            int version,
            boolean active,
            double ceiling,
            double threshold,
            String timezone,
            String currency,
            RollingHeadcountPlanTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.version = version;
        this.active = active;
        this.ceiling = ceiling;
        this.threshold = threshold;
        this.timezone = timezone;
        this.currency = currency;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCurrency() {
        return currency;
    }

    public RollingHeadcountPlanTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(RollingHeadcountPlanTemplateStatus status) {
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

    public boolean canMoveTo(RollingHeadcountPlanTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingHeadcountPlanTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling headcount plan template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling headcount plan template", code);
    }

    public double effectiveVolume() {
        return Math.round((ceiling + (double) quantity) * 100.0) / 100.0;
    }

    public RollingHeadcountPlanTemplate copy() {
        return new RollingHeadcountPlanTemplate(
                code,
                title,
                bookingDate,
                quantity,
                version,
                active,
                ceiling,
                threshold,
                timezone,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
