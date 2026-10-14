package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.text.Text;

/** One purchase card notice, with what the planners need to act on it. */
public final class PurchaseCardNotice {
    private final String code;
    private final String title;
    private final double discount;
    private int endsAt;
    private final int quantity;
    private final int valueDate;
    private final int batchSize;
    private PurchaseCardNoticeStatus status;

    public PurchaseCardNotice(
            String code,
            String title,
            double discount,
            int endsAt,
            int quantity,
            int valueDate,
            int batchSize,
            PurchaseCardNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.endsAt = endsAt;
        this.quantity = quantity;
        this.valueDate = valueDate;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PurchaseCardNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardNoticeStatus status) {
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

    public boolean canMoveTo(PurchaseCardNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PurchaseCardNoticeStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == PurchaseCardNoticeStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) valueDate - (double) quantity) * 100.0) / 100.0;
    }

    public PurchaseCardNotice copy() {
        return new PurchaseCardNotice(code, title, discount, endsAt, quantity, valueDate, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
