package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;

/** A regional billing segment. Its code is unique within a tenant. */
public final class RegionalBillingSegment {
    private final String code;
    private String title;
    private final String segment;
    private String locale;
    private int priority;
    private final String timezone;
    private final double principal;
    private RegionalBillingSegmentStatus status;

    public RegionalBillingSegment(
            String code,
            String title,
            String segment,
            String locale,
            int priority,
            String timezone,
            double principal,
            RegionalBillingSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.locale = locale;
        this.priority = priority;
        this.timezone = timezone;
        this.principal = principal;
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

    public String getSegment() {
        return segment;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getPrincipal() {
        return principal;
    }

    public RegionalBillingSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBillingSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalBillingSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalBillingSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional billing segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round((principal + (double) priority) * 100.0) / 100.0;
    }

    public RegionalBillingSegment copy() {
        return new RegionalBillingSegment(code, title, segment, locale, priority, timezone, principal, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
