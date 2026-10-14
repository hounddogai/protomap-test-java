package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;

/** A rolling provision assignment. Its code is unique within a tenant. */
public final class RollingProvisionAssignment {
    private String code;
    private String title;
    private final String locale;
    private int expiresAt;
    private final boolean archived;
    private final int valueDate;
    private final String externalRef;
    private final double discount;
    private final String name;
    private final double ratio;
    private final int createdAt;
    private RollingProvisionAssignmentStatus status;

    public RollingProvisionAssignment(
            String code,
            String title,
            String locale,
            int expiresAt,
            boolean archived,
            int valueDate,
            String externalRef,
            double discount,
            String name,
            double ratio,
            int createdAt,
            RollingProvisionAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.expiresAt = expiresAt;
        this.archived = archived;
        this.valueDate = valueDate;
        this.externalRef = externalRef;
        this.discount = discount;
        this.name = name;
        this.ratio = ratio;
        this.createdAt = createdAt;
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

    public String getLocale() {
        return locale;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public RollingProvisionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RollingProvisionAssignmentStatus status) {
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

    public boolean canMoveTo(RollingProvisionAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingProvisionAssignmentStatus.IN_REVIEW;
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
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RollingProvisionAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RollingProvisionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling provision assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling provision assignment", code);
    }

    public double effectiveValue() {
        return Math.round((double) expiresAt * ratio * 100.0) / 100.0;
    }

    public RollingProvisionAssignment copy() {
        return new RollingProvisionAssignment(
                code,
                title,
                locale,
                expiresAt,
                archived,
                valueDate,
                externalRef,
                discount,
                name,
                ratio,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
