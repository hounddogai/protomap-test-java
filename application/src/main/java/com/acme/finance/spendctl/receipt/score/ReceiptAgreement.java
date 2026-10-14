package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.text.Text;

/** One receipt agreement, with what the planners need to act on it. */
public final class ReceiptAgreement {
    private final String code;
    private String title;
    private String region;
    private final boolean archived;
    private double taxRate;
    private int createdAt;
    private ReceiptAgreementStatus status;

    public ReceiptAgreement(
            String code,
            String title,
            String region,
            boolean archived,
            double taxRate,
            int createdAt,
            ReceiptAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.archived = archived;
        this.taxRate = taxRate;
        this.createdAt = createdAt;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public ReceiptAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptAgreementStatus status) {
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

    public boolean canMoveTo(ReceiptAgreementStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReceiptAgreementStatus.RUNNING || next == ReceiptAgreementStatus.DONE;
            }
            case QUEUED -> {
                return next == ReceiptAgreementStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ReceiptAgreementStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round((taxRate + (double) createdAt) * 100.0) / 100.0;
    }

    public ReceiptAgreement copy() {
        return new ReceiptAgreement(code, title, region, archived, taxRate, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
