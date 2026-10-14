package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;

/** One nav template, with what the planners need to act on it. */
public final class NavTemplate {
    private final String code;
    private final String name;
    private final String counterparty;
    private final String phone;
    private final double exposure;
    private final String timezone;
    private final double budget;
    private final boolean pinned;
    private final int limit;
    private NavTemplateStatus status;

    public NavTemplate(
            String code,
            String name,
            String counterparty,
            String phone,
            double exposure,
            String timezone,
            double budget,
            boolean pinned,
            int limit,
            NavTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.phone = phone;
        this.exposure = exposure;
        this.timezone = timezone;
        this.budget = budget;
        this.pinned = pinned;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getPhone() {
        return phone;
    }

    public double getExposure() {
        return exposure;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getLimit() {
        return limit;
    }

    public NavTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(NavTemplateStatus status) {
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

    public boolean canMoveTo(NavTemplateStatus next) {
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
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == NavTemplateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NavTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "nav template", code);
    }

    public double weightedVolume() {
        return Math.round((double) limit * exposure * 100.0) / 100.0;
    }

    public NavTemplate copy() {
        return new NavTemplate(code, name, counterparty, phone, exposure, timezone, budget, pinned, limit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
