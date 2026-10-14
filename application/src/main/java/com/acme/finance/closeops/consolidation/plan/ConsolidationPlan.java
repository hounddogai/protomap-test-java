package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.text.Text;

/** A consolidation plan as the consolidation team keeps it. */
public final class ConsolidationPlan {
    private String code;
    private final String title;
    private String externalRef;
    private String region;
    private final String contactEmail;
    private final double discount;
    private final String name;
    private int startsAt;
    private ConsolidationPlanStatus status;

    public ConsolidationPlan(
            String code,
            String title,
            String externalRef,
            String region,
            String contactEmail,
            double discount,
            String name,
            int startsAt,
            ConsolidationPlanStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.region = region;
        this.contactEmail = contactEmail;
        this.discount = discount;
        this.name = name;
        this.startsAt = startsAt;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getDiscount() {
        return discount;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ConsolidationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationPlanStatus status) {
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

    public boolean canMoveTo(ConsolidationPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ConsolidationPlanStatus.REJECTED || next == ConsolidationPlanStatus.WITHDRAWN;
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

    public void moveTo(ConsolidationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "consolidation plan", code);
    }

    public double projectedValue() {
        return Math.round((double) startsAt * discount * 100.0) / 100.0;
    }

    public ConsolidationPlan copy() {
        return new ConsolidationPlan(code, title, externalRef, region, contactEmail, discount, name, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
