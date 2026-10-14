package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a receipt allocation and its current status. */
public final class ReceiptAllocation {
    private final String code;
    private final String title;
    private final int batchSize;
    private final boolean archived;
    private String costCenter;
    private String reviewer;
    private final String category;
    private final int sequence;
    private int tenorDays;
    private final String glAccount;
    private ReceiptAllocationStatus status;

    public ReceiptAllocation(
            String code,
            String title,
            int batchSize,
            boolean archived,
            String costCenter,
            String reviewer,
            String category,
            int sequence,
            int tenorDays,
            String glAccount,
            ReceiptAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.archived = archived;
        this.costCenter = costCenter;
        this.reviewer = reviewer;
        this.category = category;
        this.sequence = sequence;
        this.tenorDays = tenorDays;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getCategory() {
        return category;
    }

    public int getSequence() {
        return sequence;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ReceiptAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ReceiptAllocationStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) sequence * (double) tenorDays * 100.0) / 100.0;
    }

    public ReceiptAllocation copy() {
        return new ReceiptAllocation(
                code,
                title,
                batchSize,
                archived,
                costCenter,
                reviewer,
                category,
                sequence,
                tenorDays,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
