package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.text.Text;

/** One nav target, with what the planners need to act on it. */
public final class NavTarget {
    private final String code;
    private final String name;
    private final String locale;
    private final String timezone;
    private final double ceiling;
    private final double cost;
    private final String title;
    private final String ownerId;
    private final double interestRate;
    private final String invoiceRef;
    private final int durationMinutes;
    private NavTargetStatus status;

    public NavTarget(
            String code,
            String name,
            String locale,
            String timezone,
            double ceiling,
            double cost,
            String title,
            String ownerId,
            double interestRate,
            String invoiceRef,
            int durationMinutes,
            NavTargetStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.timezone = timezone;
        this.ceiling = ceiling;
        this.cost = cost;
        this.title = title;
        this.ownerId = ownerId;
        this.interestRate = interestRate;
        this.invoiceRef = invoiceRef;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLocale() {
        return locale;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getCost() {
        return cost;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public NavTargetStatus getStatus() {
        return status;
    }

    public void setStatus(NavTargetStatus status) {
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

    public boolean canMoveTo(NavTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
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
                return next == NavTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(NavTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((ceiling + interestRate) * 100.0) / 100.0;
    }

    public NavTarget copy() {
        return new NavTarget(
                code,
                name,
                locale,
                timezone,
                ceiling,
                cost,
                title,
                ownerId,
                interestRate,
                invoiceRef,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
