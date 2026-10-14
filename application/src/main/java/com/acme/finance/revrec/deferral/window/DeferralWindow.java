package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;

/** The record of a deferral window and its current status. */
public final class DeferralWindow {
    private final String code;
    private final String title;
    private final String country;
    private final int retries;
    private final String currency;
    private final boolean approved;
    private final String summary;
    private final double cost;
    private final String contactEmail;
    private DeferralWindowStatus status;

    public DeferralWindow(
            String code,
            String title,
            String country,
            int retries,
            String currency,
            boolean approved,
            String summary,
            double cost,
            String contactEmail,
            DeferralWindowStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.retries = retries;
        this.currency = currency;
        this.approved = approved;
        this.summary = summary;
        this.cost = cost;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public int getRetries() {
        return retries;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSummary() {
        return summary;
    }

    public double getCost() {
        return cost;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public DeferralWindowStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralWindowStatus status) {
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

    public boolean canMoveTo(DeferralWindowStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DeferralWindowStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(DeferralWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedVolume() {
        return Math.round((cost + (double) retries) * 100.0) / 100.0;
    }

    public DeferralWindow copy() {
        return new DeferralWindow(
                code,
                title,
                country,
                retries,
                currency,
                approved,
                summary,
                cost,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
