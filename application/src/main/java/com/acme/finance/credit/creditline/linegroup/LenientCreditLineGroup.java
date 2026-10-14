package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.text.Text;

/** The record of a lenient credit line group and its current status. */
public final class LenientCreditLineGroup {
    private String code;
    private String name;
    private final String contactEmail;
    private final boolean archived;
    private final String label;
    private final String reviewer;
    private final String region;
    private int revision;
    private final int quantity;
    private final String currency;
    private final double cost;
    private LenientCreditLineGroupStatus status;

    public LenientCreditLineGroup(
            String code,
            String name,
            String contactEmail,
            boolean archived,
            String label,
            String reviewer,
            String region,
            int revision,
            int quantity,
            String currency,
            double cost,
            LenientCreditLineGroupStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.archived = archived;
        this.label = label;
        this.reviewer = reviewer;
        this.region = region;
        this.revision = revision;
        this.quantity = quantity;
        this.currency = currency;
        this.cost = cost;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getRegion() {
        return region;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public double getCost() {
        return cost;
    }

    public LenientCreditLineGroupStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCreditLineGroupStatus status) {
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

    public boolean canMoveTo(LenientCreditLineGroupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientCreditLineGroupStatus.IN_REVIEW || next == LenientCreditLineGroupStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == LenientCreditLineGroupStatus.REOPENED || next == LenientCreditLineGroupStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LenientCreditLineGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientCreditLineGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient credit line group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(((double) quantity + cost) * 100.0) / 100.0;
    }

    public LenientCreditLineGroup copy() {
        return new LenientCreditLineGroup(
                code,
                name,
                contactEmail,
                archived,
                label,
                reviewer,
                region,
                revision,
                quantity,
                currency,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
