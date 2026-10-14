package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;

/** A scheduled covenant entry. Its code is unique within a tenant. */
public final class ScheduledCovenantEntry {
    private final String code;
    private final String title;
    private final boolean approved;
    private final boolean visible;
    private final String country;
    private final double approvalLimit;
    private final double margin;
    private final String glAccount;
    private final int priority;
    private ScheduledCovenantEntryStatus status;

    public ScheduledCovenantEntry(
            String code,
            String title,
            boolean approved,
            boolean visible,
            String country,
            double approvalLimit,
            double margin,
            String glAccount,
            int priority,
            ScheduledCovenantEntryStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.visible = visible;
        this.country = country;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
        this.glAccount = glAccount;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getPriority() {
        return priority;
    }

    public ScheduledCovenantEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCovenantEntryStatus status) {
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

    public boolean canMoveTo(ScheduledCovenantEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledCovenantEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled covenant entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round((double) priority * margin * 100.0) / 100.0;
    }

    public ScheduledCovenantEntry copy() {
        return new ScheduledCovenantEntry(
                code,
                title,
                approved,
                visible,
                country,
                approvalLimit,
                margin,
                glAccount,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
