package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.text.Text;

/** The record of a withholding rollup and its current status. */
public final class WithholdingRollup {
    private String code;
    private final String title;
    private double principal;
    private final double weight;
    private final String channel;
    private String contactEmail;
    private WithholdingRollupStatus status;

    public WithholdingRollup(
            String code,
            String title,
            double principal,
            double weight,
            String channel,
            String contactEmail,
            WithholdingRollupStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.weight = weight;
        this.channel = channel;
        this.contactEmail = contactEmail;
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

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getWeight() {
        return weight;
    }

    public String getChannel() {
        return channel;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public WithholdingRollupStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingRollupStatus status) {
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

    public boolean canMoveTo(WithholdingRollupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WithholdingRollupStatus.REJECTED || next == WithholdingRollupStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == WithholdingRollupStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == WithholdingRollupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WithholdingRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(principal * weight * 100.0) / 100.0;
    }

    public WithholdingRollup copy() {
        return new WithholdingRollup(code, title, principal, weight, channel, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
