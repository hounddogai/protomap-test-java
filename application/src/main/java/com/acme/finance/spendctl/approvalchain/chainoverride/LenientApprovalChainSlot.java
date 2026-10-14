package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a lenient approval chain slot and its current status. */
public final class LenientApprovalChainSlot {
    private final String code;
    private final String label;
    private final List<String> tags;
    private final double weight;
    private final boolean approved;
    private int windowDays;
    private final String costCenter;
    private String country;
    private LenientApprovalChainSlotStatus status;

    public LenientApprovalChainSlot(
            String code,
            String label,
            List<String> tags,
            double weight,
            boolean approved,
            int windowDays,
            String costCenter,
            String country,
            LenientApprovalChainSlotStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.weight = weight;
        this.approved = approved;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public LenientApprovalChainSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LenientApprovalChainSlotStatus status) {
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

    public boolean canMoveTo(LenientApprovalChainSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientApprovalChainSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient approval chain slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient approval chain slot", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round(((double) windowDays - weight) * 100.0) / 100.0;
    }

    public LenientApprovalChainSlot copy() {
        return new LenientApprovalChainSlot(
                code,
                label,
                tags,
                weight,
                approved,
                windowDays,
                costCenter,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
