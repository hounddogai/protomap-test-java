package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled withholding notice and its current status. */
public final class ScheduledWithholdingNotice {
    private String code;
    private final String name;
    private final boolean approved;
    private final double cost;
    private int sequence;
    private String contactEmail;
    private final String externalRef;
    private double floorValue;
    private final int batchSize;
    private final double weight;
    private ScheduledWithholdingNoticeStatus status;

    public ScheduledWithholdingNotice(
            String code,
            String name,
            boolean approved,
            double cost,
            int sequence,
            String contactEmail,
            String externalRef,
            double floorValue,
            int batchSize,
            double weight,
            ScheduledWithholdingNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.cost = cost;
        this.sequence = sequence;
        this.contactEmail = contactEmail;
        this.externalRef = externalRef;
        this.floorValue = floorValue;
        this.batchSize = batchSize;
        this.weight = weight;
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

    public boolean isApproved() {
        return approved;
    }

    public double getCost() {
        return cost;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getWeight() {
        return weight;
    }

    public ScheduledWithholdingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledWithholdingNoticeStatus status) {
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

    public boolean canMoveTo(ScheduledWithholdingNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(ScheduledWithholdingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled withholding notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(cost * (double) batchSize * 100.0) / 100.0;
    }

    public ScheduledWithholdingNotice copy() {
        return new ScheduledWithholdingNotice(
                code,
                name,
                approved,
                cost,
                sequence,
                contactEmail,
                externalRef,
                floorValue,
                batchSize,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
