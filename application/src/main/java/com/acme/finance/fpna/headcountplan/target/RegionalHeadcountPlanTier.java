package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;

/** The record of a regional headcount plan tier and its current status. */
public final class RegionalHeadcountPlanTier {
    private String code;
    private String name;
    private final String country;
    private String contactEmail;
    private final String channel;
    private final int priority;
    private RegionalHeadcountPlanTierStatus status;

    public RegionalHeadcountPlanTier(
            String code,
            String name,
            String country,
            String contactEmail,
            String channel,
            int priority,
            RegionalHeadcountPlanTierStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.priority = priority;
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

    public String getCountry() {
        return country;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public int getPriority() {
        return priority;
    }

    public RegionalHeadcountPlanTierStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalHeadcountPlanTierStatus status) {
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

    public boolean canMoveTo(RegionalHeadcountPlanTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalHeadcountPlanTierStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RegionalHeadcountPlanTierStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == RegionalHeadcountPlanTierStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RegionalHeadcountPlanTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalHeadcountPlanTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional headcount plan tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public RegionalHeadcountPlanTier copy() {
        return new RegionalHeadcountPlanTier(code, name, country, contactEmail, channel, priority, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
