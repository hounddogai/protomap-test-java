package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a provision review and its current status. */
public final class ProvisionReview {
    private String code;
    private String title;
    private final String summary;
    private final double exposure;
    private String timezone;
    private final String counterparty;
    private final int priority;
    private final double budget;
    private final String glAccount;
    private final double ceiling;
    private final boolean pinned;
    private ProvisionReviewStatus status;

    public ProvisionReview(
            String code,
            String title,
            String summary,
            double exposure,
            String timezone,
            String counterparty,
            int priority,
            double budget,
            String glAccount,
            double ceiling,
            boolean pinned,
            ProvisionReviewStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.exposure = exposure;
        this.timezone = timezone;
        this.counterparty = counterparty;
        this.priority = priority;
        this.budget = budget;
        this.glAccount = glAccount;
        this.ceiling = ceiling;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public double getExposure() {
        return exposure;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public double getBudget() {
        return budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ProvisionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round(((double) priority - budget) * 100.0) / 100.0;
    }

    public ProvisionReview copy() {
        return new ProvisionReview(
                code,
                title,
                summary,
                exposure,
                timezone,
                counterparty,
                priority,
                budget,
                glAccount,
                ceiling,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
