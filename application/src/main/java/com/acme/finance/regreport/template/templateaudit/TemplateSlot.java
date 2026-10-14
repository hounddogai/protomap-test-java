package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;

/** The record of a template slot and its current status. */
public final class TemplateSlot {
    private String code;
    private String title;
    private int updatedAt;
    private String name;
    private final String invoiceRef;
    private TemplateSlotStatus status;

    public TemplateSlot(
            String code,
            String title,
            int updatedAt,
            String name,
            String invoiceRef,
            TemplateSlotStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.name = name;
        this.invoiceRef = invoiceRef;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public TemplateSlotStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateSlotStatus status) {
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

    public boolean canMoveTo(TemplateSlotStatus next) {
        switch (status) {
            case NEW -> {
                return next == TemplateSlotStatus.QUEUED || next == TemplateSlotStatus.DONE;
            }
            case QUEUED -> {
                return next == TemplateSlotStatus.DONE;
            }
            case RUNNING -> {
                return next == TemplateSlotStatus.DONE || next == TemplateSlotStatus.FAILED;
            }
            case DONE -> {
                return next == TemplateSlotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TemplateSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "template slot", code);
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public TemplateSlot copy() {
        return new TemplateSlot(code, title, updatedAt, name, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
