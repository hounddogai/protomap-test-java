package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a manual contract allocation and its current status. */
public final class ManualContractAllocation {
    private final String code;
    private String title;
    private int tenorDays;
    private final String channel;
    private final int windowDays;
    private final String contactEmail;
    private final double exposure;
    private ManualContractAllocationStatus status;

    public ManualContractAllocation(
            String code,
            String title,
            int tenorDays,
            String channel,
            int windowDays,
            String contactEmail,
            double exposure,
            ManualContractAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.windowDays = windowDays;
        this.contactEmail = contactEmail;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getExposure() {
        return exposure;
    }

    public ManualContractAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ManualContractAllocationStatus status) {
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

    public boolean canMoveTo(ManualContractAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualContractAllocationStatus.REJECTED || next == ManualContractAllocationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ManualContractAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ManualContractAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualContractAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual contract allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(((double) tenorDays - exposure) * 100.0) / 100.0;
    }

    public ManualContractAllocation copy() {
        return new ManualContractAllocation(
                code,
                title,
                tenorDays,
                channel,
                windowDays,
                contactEmail,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
