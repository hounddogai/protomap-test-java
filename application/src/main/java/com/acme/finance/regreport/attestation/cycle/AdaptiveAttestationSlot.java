package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;

/** A adaptive attestation slot as the attestation team keeps it. */
public final class AdaptiveAttestationSlot {
    private String code;
    private String title;
    private String locale;
    private final String category;
    private int attempts;
    private final String phone;
    private int expiresAt;
    private final int priority;
    private double ceiling;
    private final String source;
    private final int batchSize;
    private AdaptiveAttestationSlotStatus status;

    public AdaptiveAttestationSlot(
            String code,
            String title,
            String locale,
            String category,
            int attempts,
            String phone,
            int expiresAt,
            int priority,
            double ceiling,
            String source,
            int batchSize,
            AdaptiveAttestationSlotStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.category = category;
        this.attempts = attempts;
        this.phone = phone;
        this.expiresAt = expiresAt;
        this.priority = priority;
        this.ceiling = ceiling;
        this.source = source;
        this.batchSize = batchSize;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getCategory() {
        return category;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getPhone() {
        return phone;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getPriority() {
        return priority;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getSource() {
        return source;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public AdaptiveAttestationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAttestationSlotStatus status) {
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

    public boolean canMoveTo(AdaptiveAttestationSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveAttestationSlotStatus.SCHEDULED || next == AdaptiveAttestationSlotStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AdaptiveAttestationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive attestation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedLoad() {
        return Math.round(ceiling * (double) attempts * 100.0) / 100.0;
    }

    public AdaptiveAttestationSlot copy() {
        return new AdaptiveAttestationSlot(
                code,
                title,
                locale,
                category,
                attempts,
                phone,
                expiresAt,
                priority,
                ceiling,
                source,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
