package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;

/** A manual approval chain claim as the approval chain team keeps it. */
public final class ManualApprovalChainClaim {
    private final String code;
    private String name;
    private String locale;
    private int startsAt;
    private String description;
    private int version;
    private final double ceiling;
    private ManualApprovalChainClaimStatus status;

    public ManualApprovalChainClaim(
            String code,
            String name,
            String locale,
            int startsAt,
            String description,
            int version,
            double ceiling,
            ManualApprovalChainClaimStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.startsAt = startsAt;
        this.description = description;
        this.version = version;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ManualApprovalChainClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ManualApprovalChainClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualApprovalChainClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ManualApprovalChainClaimStatus.SUSPENDED || next == ManualApprovalChainClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ManualApprovalChainClaimStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ManualApprovalChainClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ManualApprovalChainClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual approval chain claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "manual approval chain claim", code);
    }

    public double netValue() {
        return Math.round((double) version * (double) startsAt * 100.0) / 100.0;
    }

    public ManualApprovalChainClaim copy() {
        return new ManualApprovalChainClaim(code, name, locale, startsAt, description, version, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
