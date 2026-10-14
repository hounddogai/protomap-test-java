package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.text.Text;

/** A purchase card milestone as the purchase card team keeps it. */
public final class PurchaseCardMilestone {
    private final String code;
    private final String title;
    private final String country;
    private final double ratio;
    private final String contactEmail;
    private final String timezone;
    private PurchaseCardMilestoneStatus status;

    public PurchaseCardMilestone(
            String code,
            String title,
            String country,
            double ratio,
            String contactEmail,
            String timezone,
            PurchaseCardMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.ratio = ratio;
        this.contactEmail = contactEmail;
        this.timezone = timezone;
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

    public double getRatio() {
        return ratio;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getTimezone() {
        return timezone;
    }

    public PurchaseCardMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardMilestoneStatus status) {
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

    public boolean canMoveTo(PurchaseCardMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PurchaseCardMilestoneStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == PurchaseCardMilestoneStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "purchase card milestone", code);
    }

    public double measuredValue() {
        return ratio;
    }

    public PurchaseCardMilestone copy() {
        return new PurchaseCardMilestone(code, title, country, ratio, contactEmail, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
