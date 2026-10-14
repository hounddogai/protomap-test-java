package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;

/** A headcount plan proposal as the headcount plan team keeps it. */
public final class HeadcountPlanProposal {
    private final String code;
    private final String name;
    private final double discount;
    private final String unit;
    private final String category;
    private final int tenorDays;
    private final String costCenter;
    private final String invoiceRef;
    private final String channel;
    private final String label;
    private HeadcountPlanProposalStatus status;

    public HeadcountPlanProposal(
            String code,
            String name,
            double discount,
            String unit,
            String category,
            int tenorDays,
            String costCenter,
            String invoiceRef,
            String channel,
            String label,
            HeadcountPlanProposalStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.unit = unit;
        this.category = category;
        this.tenorDays = tenorDays;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public String getUnit() {
        return unit;
    }

    public String getCategory() {
        return category;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public String getLabel() {
        return label;
    }

    public HeadcountPlanProposalStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == HeadcountPlanProposalStatus.REVOKED || next == HeadcountPlanProposalStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == HeadcountPlanProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan proposal", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) tenorDays + discount) * 100.0) / 100.0;
    }

    public HeadcountPlanProposal copy() {
        return new HeadcountPlanProposal(
                code,
                name,
                discount,
                unit,
                category,
                tenorDays,
                costCenter,
                invoiceRef,
                channel,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
