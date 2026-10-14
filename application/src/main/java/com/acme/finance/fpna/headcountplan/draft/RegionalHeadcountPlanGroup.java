package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;

/** A regional headcount plan group. Its code is unique within a tenant. */
public final class RegionalHeadcountPlanGroup {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String source;
    private final double taxRate;
    private int createdAt;
    private final String contactEmail;
    private final int priority;
    private final String summary;
    private RegionalHeadcountPlanGroupStatus status;

    public RegionalHeadcountPlanGroup(
            String code,
            String title,
            String costCenter,
            String source,
            double taxRate,
            int createdAt,
            String contactEmail,
            int priority,
            String summary,
            RegionalHeadcountPlanGroupStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.source = source;
        this.taxRate = taxRate;
        this.createdAt = createdAt;
        this.contactEmail = contactEmail;
        this.priority = priority;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSource() {
        return source;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getPriority() {
        return priority;
    }

    public String getSummary() {
        return summary;
    }

    public RegionalHeadcountPlanGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalHeadcountPlanGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalHeadcountPlanGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalHeadcountPlanGroupStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == RegionalHeadcountPlanGroupStatus.DONE || next == RegionalHeadcountPlanGroupStatus.FAILED;
            }
            case DONE -> {
                return next == RegionalHeadcountPlanGroupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalHeadcountPlanGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional headcount plan group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional headcount plan group", code);
    }

    public double adjustedExposure() {
        return Math.round((double) createdAt * taxRate * 100.0) / 100.0;
    }

    public RegionalHeadcountPlanGroup copy() {
        return new RegionalHeadcountPlanGroup(
                code,
                title,
                costCenter,
                source,
                taxRate,
                createdAt,
                contactEmail,
                priority,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
