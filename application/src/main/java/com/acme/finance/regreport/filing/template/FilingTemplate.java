package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;

/** One filing template, with what the planners need to act on it. */
public final class FilingTemplate {
    private final String code;
    private String title;
    private final double principal;
    private int startsAt;
    private int quantity;
    private String checksum;
    private FilingTemplateStatus status;

    public FilingTemplate(
            String code,
            String title,
            double principal,
            int startsAt,
            int quantity,
            String checksum,
            FilingTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.startsAt = startsAt;
        this.quantity = quantity;
        this.checksum = checksum;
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

    public double getPrincipal() {
        return principal;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public FilingTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(FilingTemplateStatus status) {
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

    public boolean canMoveTo(FilingTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FilingTemplateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == FilingTemplateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FilingTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) quantity - (double) startsAt) * 100.0) / 100.0;
    }

    public FilingTemplate copy() {
        return new FilingTemplate(code, title, principal, startsAt, quantity, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
