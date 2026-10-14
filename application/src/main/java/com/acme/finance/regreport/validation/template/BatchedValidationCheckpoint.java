package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;

/** The record of a batched validation checkpoint and its current status. */
public final class BatchedValidationCheckpoint {
    private String code;
    private String title;
    private String fiscalPeriod;
    private final double discount;
    private final boolean visible;
    private String category;
    private final int tenorDays;
    private final String contactEmail;
    private final int quantity;
    private final int graceDays;
    private BatchedValidationCheckpointStatus status;

    public BatchedValidationCheckpoint(
            String code,
            String title,
            String fiscalPeriod,
            double discount,
            boolean visible,
            String category,
            int tenorDays,
            String contactEmail,
            int quantity,
            int graceDays,
            BatchedValidationCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.discount = discount;
        this.visible = visible;
        this.category = category;
        this.tenorDays = tenorDays;
        this.contactEmail = contactEmail;
        this.quantity = quantity;
        this.graceDays = graceDays;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public BatchedValidationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedValidationCheckpointStatus status) {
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

    public boolean canMoveTo(BatchedValidationCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == BatchedValidationCheckpointStatus.DONE || next == BatchedValidationCheckpointStatus.FAILED;
            }
            case RUNNING -> {
                return next == BatchedValidationCheckpointStatus.DONE;
            }
            case DONE -> {
                return next == BatchedValidationCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BatchedValidationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched validation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedVolume() {
        return Math.round((discount - (double) quantity) * 100.0) / 100.0;
    }

    public BatchedValidationCheckpoint copy() {
        return new BatchedValidationCheckpoint(
                code,
                title,
                fiscalPeriod,
                discount,
                visible,
                category,
                tenorDays,
                contactEmail,
                quantity,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
