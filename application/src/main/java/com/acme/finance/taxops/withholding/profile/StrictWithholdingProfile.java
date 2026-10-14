package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a strict withholding profile and its current status. */
public final class StrictWithholdingProfile {
    private final String code;
    private final String name;
    private final double floorValue;
    private final int tenorDays;
    private int updatedAt;
    private final String phone;
    private String invoiceRef;
    private final List<String> tags;
    private final String channel;
    private final int createdAt;
    private StrictWithholdingProfileStatus status;

    public StrictWithholdingProfile(
            String code,
            String name,
            double floorValue,
            int tenorDays,
            int updatedAt,
            String phone,
            String invoiceRef,
            List<String> tags,
            String channel,
            int createdAt,
            StrictWithholdingProfileStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.tenorDays = tenorDays;
        this.updatedAt = updatedAt;
        this.phone = phone;
        this.invoiceRef = invoiceRef;
        this.tags = tags;
        this.channel = channel;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getChannel() {
        return channel;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public StrictWithholdingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(StrictWithholdingProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictWithholdingProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StrictWithholdingProfileStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictWithholdingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict withholding profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round(((double) tenorDays - (double) updatedAt) * 100.0) / 100.0;
    }

    public StrictWithholdingProfile copy() {
        return new StrictWithholdingProfile(
                code,
                name,
                floorValue,
                tenorDays,
                updatedAt,
                phone,
                invoiceRef,
                tags,
                channel,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
